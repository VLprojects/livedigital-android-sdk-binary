package space.livedigital.example.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import space.livedigital.example.logger.ConsoleLogger
import space.livedigital.sdk.engine.LiveDigitalEngine
import space.livedigital.sdk.engine.entities.LiveDigitalSDKEnvironment
import space.livedigital.sdk.engine.StockLiveDigitalEngine

val liveDigitalEngineModule = module {

    factory<LiveDigitalEngine> { params ->
        val signalingApiUrl = params.values.getOrNull(0) as? String
        val environment = signalingApiUrl
            ?.let { LiveDigitalSDKEnvironment(signalingApiUrl = it) }
            ?: LiveDigitalSDKEnvironment()
        StockLiveDigitalEngine(
            context = androidContext(),
            environment = environment,
            userAgent = "",
            externalLoggers = listOf(ConsoleLogger)
        )
    }
}
