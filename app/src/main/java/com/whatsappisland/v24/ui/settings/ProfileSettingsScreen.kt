package com.whatsappisland.v24.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whatsappisland.v24.data.IslandPrefs
import com.whatsappisland.v24.ui.theme.GlassCard
import com.whatsappisland.v24.ui.theme.IslandColors

@Composable
fun ProfileSettingsScreen(
    colors: IslandColors,
    prefs: IslandPrefs,
    onTogglePause: (Boolean) -> Unit,
    onClearCache: () -> Unit,
    onResetProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    var workAppsOn by remember { mutableStateOf(!prefs.isWorkProfilePaused) }
    var contactsOn by remember { mutableStateOf(prefs.crossProfileContacts) }
    var calendarOn by remember { mutableStateOf(prefs.crossProfileCalendar) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        GlassCard(colors = colors, radius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Setelan profil kerja", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Aplikasi kerja", color = colors.textPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = workAppsOn, onCheckedChange = { workAppsOn = it; onTogglePause(!it) })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Telusuri aplikasi pribadi untuk kontak direktori kerja", color = colors.textPrimary, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Switch(checked = contactsOn, onCheckedChange = { contactsOn = it; prefs.crossProfileContacts = it })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Kalender lintas profil", color = colors.textPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = calendarOn, onCheckedChange = { calendarOn = it; prefs.crossProfileCalendar = it })
                }
                Text(
                    "Jika dinonaktifkan, aplikasi kerja dijeda dan tidak dapat diakses atau mengirimkan notifikasi",
                    color = colors.textSecondary,
                    fontSize = 12.sp
                )
            }
        }

        GlassCard(colors = colors, radius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Perawatan & Reset", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary)
                OutlinedButton(onClick = onClearCache, shape = RoundedCornerShape(999.dp), modifier = Modifier.fillMaxWidth()) {
                    Text("Bersihkan Cache Ekstraksi", color = colors.accentBlue, fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = onResetProfile,
                    colors = ButtonDefaults.buttonColors(containerColor = colors.danger),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("Hapus Profil Kerja Lama & Ulangi", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
