package nl.sequels.game1024

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.WindowManager

class MainActivity : Activity(), GameView.Listener {
    private lateinit var game: Game
    private var vibrator: Vibrator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        vibrator = getSystemService(Vibrator::class.java)
        game = Game()
        game.best = prefs().getInt("best1024", 0)
        prefs().getString("game", null)?.let { game.restore(it) }
        setContentView(GameView(this, game, this))
    }

    // Also covers EXIT, the hardware button and the system closing the app in the background.
    override fun onPause() {
        super.onPause()
        prefs().edit().putString("game", game.save()).putInt("best1024", game.best).apply()
    }

    private fun prefs() = getSharedPreferences("game1024", Context.MODE_PRIVATE)

    // Haptic feedback instead of sound effects
    override fun onMerge() = buzz(VibrationEffect.createPredefined(VibrationEffect.EFFECT_TICK))
    override fun onRotate() = buzz(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
    override fun onWin() = buzz(VibrationEffect.createWaveform(longArrayOf(0, 60, 60, 60, 60, 200), -1))
    override fun onGameOver() = buzz(VibrationEffect.createWaveform(longArrayOf(0, 250, 80, 400), -1))

    override fun onExit() = finish()

    private fun buzz(effect: VibrationEffect) {
        try { vibrator?.vibrate(effect) } catch (_: Exception) {}
    }
}
