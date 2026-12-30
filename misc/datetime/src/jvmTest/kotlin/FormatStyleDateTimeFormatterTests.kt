import com.bselzer.ktx.datetime.format.FormatStyle
import com.bselzer.ktx.datetime.format.FormatStyleDateTimeFormatter
import kotlin.time.Instant
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.util.*
import kotlin.test.assertEquals

class FormatStyleDateTimeFormatterTests {
    private lateinit var defaultTimeZone: TimeZone
    private lateinit var defaultLocale: Locale

    @Before
    fun setup() {
        defaultTimeZone = TimeZone.getDefault()
        defaultLocale = Locale.getDefault()
        Locale.setDefault(Locale.US)
    }

    @After
    fun tearDown() {
        TimeZone.setDefault(defaultTimeZone)
        Locale.setDefault(defaultLocale)
    }

    @Test
    fun dateTime() {
        val instant = Instant.parse("2022-05-12T11:10:54.298Z")
        val formatter = FormatStyleDateTimeFormatter(FormatStyle.SHORT, FormatStyle.SHORT)

        TimeZone.setDefault(TimeZone.getTimeZone("Etc/GMT+12"))
        assertEquals("5/11/22, 11:10\u202FPM", formatter.format(instant))

        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Dacca"))
        assertEquals("5/12/22, 5:10\u202FPM", formatter.format(instant))

        TimeZone.setDefault(TimeZone.getTimeZone("Pacific/Kiritimati"))
        assertEquals("5/13/22, 1:10\u202FAM", formatter.format(instant))
    }
}
