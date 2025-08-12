package com.nikhilproject.designpatterns.structuralpattern

// Existing interface
interface MediaPlayer {
    fun play(audioType: String, fileName: String)
}

// Adaptee with incompatible interface
class Mp4Player {
    fun playMp4(fileName: String) {
        println("Playing MP4 file: $fileName")
    }
}

// Adapter to bridge interfaces
class MediaAdapter : MediaPlayer {
    private val mp4Player = Mp4Player()

    override fun play(audioType: String, fileName: String) {
        if (audioType.equals("mp4", ignoreCase = true)) {
            mp4Player.playMp4(fileName)
        } else {
            println("Unsupported format")
        }
    }
}

// Client using the adapter
fun main() {
    val player: MediaPlayer = MediaAdapter()
    player.play("mp4", "video.mp4")   // Works
    player.play("mp3", "audio.mp3")   // Unsupported
}
