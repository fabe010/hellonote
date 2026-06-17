package com.hellonote

import android.app.Application
import com.hellonote.billing.BillingManager
import com.hellonote.data.AppDatabase
import com.hellonote.data.UserPrefsDataStore

class HelloNoteApp : Application() {

    lateinit var db: AppDatabase
        private set

    lateinit var prefs: UserPrefsDataStore
        private set

    lateinit var billingManager: BillingManager
        private set

    override fun onCreate() {
        super.onCreate()
        db = AppDatabase.get(this)
        prefs = UserPrefsDataStore(this)
        billingManager = BillingManager(this, prefs)
        billingManager.connect()
    }
}
