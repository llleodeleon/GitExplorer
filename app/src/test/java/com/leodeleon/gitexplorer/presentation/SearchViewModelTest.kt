package com.leodeleon.gitexplorer.presentation

import arrow.core.Either
import com.leodeleon.gitexplorer.data.DataError
import com.leodeleon.gitexplorer.data.SearchDataSource
import com.leodeleon.gitexplorer.data.SearchResult
import com.leodeleon.gitexplorer.domain.Repository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    private val dataSource = mockk<SearchDataSource>()
    private lateinit var viewModel: SearchViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = SearchViewModel(dataSource)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `search with query less than 3 characters should not trigger search`() = runTest {
        viewModel.search("ab")
        advanceTimeBy(400L)
        assertEquals(SearchUiState.Idle, viewModel.uiState.value)
    }

    @Test
    fun `search with 3 or more characters should trigger search`() = runTest {
        val repos = listOf(Repository("repo1", "owner1", "desc1", "url1", null, null))
        val searchResult = SearchResult(repos, 100)
        coEvery { dataSource.search("abc") } returns Either.Right(searchResult)

        viewModel.search("abc")
        advanceTimeBy(400L)
        
        val expectedRepos = repos.map { it.toUiModel() }.toPersistentList()
        assertEquals(SearchUiState.Success(expectedRepos, 100), viewModel.uiState.value)
    }

    @Test
    fun `search with valid query should set state to Success`() = runTest {
        val repos = listOf(Repository("repo1", "owner1", "desc1", "url1", null, null))
        val searchResult = SearchResult(repos, 100)
        coEvery { dataSource.search("query") } returns Either.Right(searchResult)

        viewModel.search("query")

        // Advance time for debounce
        advanceTimeBy(400L)
        
        val expectedRepos = repos.map { it.toUiModel() }.toPersistentList()
        assertEquals(SearchUiState.Success(expectedRepos, 100), viewModel.uiState.value)
    }


    @Test
    fun `search with error should set state to Error`() = runTest {
        coEvery { dataSource.search("query") } returns Either.Left(DataError.Apollo("Error"))

        viewModel.search("query")
        
        // Advance time for debounce
        advanceTimeBy(400L)
        
        val state = viewModel.uiState.value

        assert(state is SearchUiState.Error)
        assertEquals("Apollo(message=Error)", (state as SearchUiState.Error).message)
    }
}
