package com.pilif139.features.cli

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CliArgsTest {

    @Test
    fun `parses named arguments`() {
        val parsed = CliArgs.parse(
            arrayOf(
                "--port=8080",
                "--url=https://example.com",
                "--strategy=lru"
            )
        )

        assertEquals(8080, parsed.port)
        assertEquals("https://example.com", parsed.url)
        assertEquals("lru", parsed.cachingStrategy)
    }

    @Test
    fun `throws exception for missing strategy agument`(){
        assertFailsWith<IllegalArgumentException> {
            CliArgs.parse(arrayOf("--url=https://example.com", "--port=8080"))
        }
    }

    @Test
    fun `throws exception for invalid port number`(){
        assertFailsWith<InvalidPortArgumentException> {
            CliArgs.parse(arrayOf("--port=invalid", "--url=https://example.com", "--strategy=lru"))
        }
    }

    @Test
    fun `throws exception for invalid url`() {
        assertFailsWith<InvalidUrlArgumentException> {
            CliArgs.parse(arrayOf("--url=ftp://example.com", "--strategy=lru"))
        }
    }

    @Test
    fun `throws exception when ttl argument is a string`() {
        assertFailsWith<InvalidTtlArgumentException> {
            CliArgs.parse(arrayOf("--ttl=invalid", "--strategy=lru"))
        }
    }

    @Test
    fun `throws exception when ttl argument is negative`() {
        assertFailsWith<InvalidTtlArgumentException> {
            CliArgs.parse(arrayOf("--ttl=-20", "--strategy=lru"))
        }
    }
}
