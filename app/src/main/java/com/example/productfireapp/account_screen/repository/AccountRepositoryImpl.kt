package com.example.productfireapp.account_screen.repository

import com.example.productfireapp.domain.dao.AccountDao
import com.example.productfireapp.domain.models.Account
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    private val dao: AccountDao
) : AccountRepository {
    override suspend fun insertAccount(item: Account): Long {
        return dao.insertAccount(item)
    }

    override suspend fun deleteAccount(id: Int): Int {
        return dao.deleteAccount(id)
    }

    override suspend fun updateAccount(item: Account): Int {
        return dao.updateAccount(item)
    }

    override fun observeAccount(): Flow<List<Account>> {
        return dao.observeAccount()
    }

    override suspend fun getAccountById(id: Int): Account? {
        return dao.getAccountById(id)
    }
}

