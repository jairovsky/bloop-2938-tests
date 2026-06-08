import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.DisplayName


class MyTest:

    @Test
    def foo(): Unit =
        Assertions.assertTrue(false)

    @Test
    def bar() =
        Assertions.assertTrue(true)

    @Test
    def baz =
        Assertions.assertTrue(true)

    @Test
    def `some better named test` =
        Assertions.assertTrue(true)