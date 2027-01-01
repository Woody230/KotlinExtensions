import com.bselzer.ktx.datetime.format.PatternDateTimeFormatter
import com.bselzer.ktx.intl.DefaultLocale
import com.bselzer.ktx.intl.Localizer
import kotlin.time.Instant
import kotlinx.datetime.toJavaLocalDateTime
import kotlinx.datetime.toLocalDateTime
import org.junit.After
import org.junit.Before
import java.time.format.DateTimeFormatter
import java.util.*
import kotlin.test.Test
import kotlin.test.assertEquals

class PatternDateTimeFormatterTests {
    private lateinit var defaultTimeZone: TimeZone
    private lateinit var defaultLocale: Locale

    @Before
    fun setup() {
        defaultTimeZone = TimeZone.getDefault()
        defaultLocale = Locale.getDefault()
    }

    @After
    fun tearDown() {
        TimeZone.setDefault(defaultTimeZone)
        Locale.setDefault(defaultLocale)
    }

    @Test
    fun instant() {
        val instant = Instant.parse("2022-05-12T11:00:00.000Z")
        val formatter = PatternDateTimeFormatter("MM/dd/yyyy")

        TimeZone.setDefault(TimeZone.getTimeZone("Etc/GMT+12"))
        assertEquals("05/11/2022", formatter.format(instant))

        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Dacca"))
        assertEquals("05/12/2022", formatter.format(instant))

        TimeZone.setDefault(TimeZone.getTimeZone("Pacific/Kiritimati"))
        assertEquals("05/13/2022", formatter.format(instant))
    }

    @Test
    fun dayOfWeek() {
        TimeZone.setDefault(TimeZone.getTimeZone("America/New_York"))

        val instant = Instant.parse("2022-05-12T11:00:00.000Z")
        val date = instant.toLocalDateTime(kotlinx.datetime.TimeZone.currentSystemDefault()).toJavaLocalDateTime()

        // --- JAVA ---
        val javaFormatter = DateTimeFormatter.ofPattern("EEEE")
        assertEquals("Thursday", javaFormatter.format(date))
        assertEquals("jeudi", javaFormatter.withLocale(Locale.FRENCH).format(date))
        assertEquals("jueves", javaFormatter.withLocale(Locale.Builder().setLanguage("es").setRegion("ES").build()).format(date))

        // --- KOTLIN ---
        val kotlinFormatter = PatternDateTimeFormatter("EEEE")
        assertEquals("Thursday", kotlinFormatter.format(instant))

        DefaultLocale = Localizer.FRENCH
        assertEquals("jeudi", kotlinFormatter.format(instant))

        DefaultLocale = Localizer.SPANISH
        assertEquals("jueves", kotlinFormatter.format(instant))
    }
}
