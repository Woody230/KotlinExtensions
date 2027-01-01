package unit

import android.content.Context
import android.content.pm.ProviderInfo
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.NetworkInfo
import android.os.Build
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.client.connectivity.CapabilityType
import com.bselzer.ktx.client.connectivity.Connectivity
import com.bselzer.ktx.client.connectivity.TransportType
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowNetworkCapabilities
import org.robolectric.shadows.ShadowNetworkInfo
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class ConnectivityHelperTests {
    private lateinit var connectivity: Connectivity

    @Before
    fun setup() {
        val info = ProviderInfo().apply {
            authority = "authority"
        }
        connectivity = Robolectric
            .buildContentProvider(Connectivity::class.java)
            .create(info)
            .get()
    }

    /** Verifies that missing network capabilities report no capability. */
    @Test
    @Config(sdk = [Build.VERSION_CODES.M])
    fun hasCapability_WithoutNetwork_ReturnsFalse() {
        // Act / Assert
        assertFalse(connectivity.hasCapability(CapabilityType.VALIDATED))
    }

    /** Verifies that missing network capabilities report no transport. */
    @Test
    @Config(sdk = [Build.VERSION_CODES.M])
    fun hasTransport_WithoutNetwork_ReturnsFalse() {
        // Act / Assert
        assertFalse(connectivity.hasTransport(TransportType.WIFI))
    }

    /** Verifies that active network capabilities report their capability, transport, and active state. */
    @Test
    @Config(sdk = [Build.VERSION_CODES.M])
    fun networkCapabilities_ReportCapabilityTransportAndActiveState() {
        // Arrange
        val context = ApplicationProvider.getApplicationContext<Context>()
        val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val shadowManager = shadowOf(manager)
        shadowManager.setActiveNetworkInfo(
            ShadowNetworkInfo.newInstance(
                NetworkInfo.DetailedState.CONNECTED,
                ConnectivityManager.TYPE_WIFI,
                0,
                true,
                NetworkInfo.State.CONNECTED
            )
        )
        val network = manager.activeNetwork
        val capabilities = ShadowNetworkCapabilities.newInstance()
        shadowOf(capabilities).apply {
            addCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
            addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
        }
        shadowManager.setNetworkCapabilities(network, capabilities)

        // Act / Assert
        assertTrue(connectivity.hasCapability(CapabilityType.VALIDATED))
        assertTrue(connectivity.hasTransport(TransportType.WIFI))
        assertTrue(runBlocking { connectivity.isActive() })
    }
}
