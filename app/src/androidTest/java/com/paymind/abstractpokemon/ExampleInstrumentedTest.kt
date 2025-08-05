package com.paymind.abstractpokemon

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.paymind.abstractpokemon", appContext.packageName)
    }
    class Charmander : AbstractPokemon(){
        override fun pokemonAttack(){
            println("Lanzallamas")
        }
        override fun pokemonEffect() {
            println("El pokemon esta Quemado")
        }
    }

    class Squirtle : AbstractPokemon(){
        override fun pokemonAttack(){
            println("Chorro de Agua")
        }

        override fun pokemonEffect() {
            println("no causa efecto")
        }
    }

    class Bulbasaur : AbstractPokemon(){
        override fun pokemonAttack(){
            println("Latigo Sepa")
      
        }

        override fun pokemonEffect() {
            println("no causa efecto")
        }
    }
}