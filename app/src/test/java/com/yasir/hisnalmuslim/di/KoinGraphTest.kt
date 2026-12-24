package com.yasir.hisnalmuslim.di

import android.content.Context
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify

/**
 * Hilt failed the build on a missing binding; Koin only fails at runtime. This walks every
 * constructor-DSL definition (`singleOf`, `viewModelOf`) and checks each parameter type is
 * provided somewhere in the graph. `Context` comes from `androidContext()` at startup.
 */
@OptIn(KoinExperimentalAPI::class)
class KoinGraphTest {
    @Test
    fun appGraphResolves() {
        module { includes(appModules) }.verify(extraTypes = listOf(Context::class))
    }
}
