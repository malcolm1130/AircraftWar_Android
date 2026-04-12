package edu.hitsz.application;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.util.Log;

import java.util.HashMap;

import edu.hitsz.R;

public class MusicService {

    private MediaPlayer bgmMediaPlayer;
    private MediaPlayer bgmBossMediaPlayer;
    private Context context;

    private SoundPool soundPool;
    private HashMap<Integer, Integer> soundPoolMap;

    public MusicService(Context context) {
        this.context = context;

        // ===== 普通 BGM =====
        bgmMediaPlayer = MediaPlayer.create(context, R.raw.bgm);
        if (bgmMediaPlayer != null) {
            bgmMediaPlayer.setLooping(true);
        }

        // ===== Boss BGM =====
        bgmBossMediaPlayer = MediaPlayer.create(context, R.raw.bgm_boss);
        if (bgmBossMediaPlayer != null) {
            bgmBossMediaPlayer.setLooping(true);
        }

        // ===== 音效 =====
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(10)
                .setAudioAttributes(audioAttributes)
                .build();

        soundPoolMap = new HashMap<>();
        soundPoolMap.put(1, soundPool.load(context, R.raw.bomb_explosion, 1));
        soundPoolMap.put(2, soundPool.load(context, R.raw.bullet_hit, 1));
        soundPoolMap.put(3, soundPool.load(context, R.raw.get_supply, 1));
        soundPoolMap.put(4, soundPool.load(context, R.raw.game_over, 1));
    }

    /* ================= Boss BGM ================= */

    public void playBossBgm() {
        if (bgmBossMediaPlayer == null) return;

        try {
            // 暂停普通 BGM（不 stop）
            if (bgmMediaPlayer != null && bgmMediaPlayer.isPlaying()) {
                bgmMediaPlayer.pause();
                bgmMediaPlayer.seekTo(0);
            }

            if (!bgmBossMediaPlayer.isPlaying()) {
                bgmBossMediaPlayer.seekTo(0);
                bgmBossMediaPlayer.start();
            }

        } catch (IllegalStateException e) {
            Log.e("MusicService", "playBossBgm error", e);
        }
    }

    /* ================= 普通 BGM ================= */

    public void playBgm() {
        if (bgmMediaPlayer == null) return;

        try {
            // 暂停 Boss BGM（不 stop）
            if (bgmBossMediaPlayer != null && bgmBossMediaPlayer.isPlaying()) {
                bgmBossMediaPlayer.pause();
                bgmBossMediaPlayer.seekTo(0);
            }

            if (!bgmMediaPlayer.isPlaying()) {
                bgmMediaPlayer.seekTo(0);
                bgmMediaPlayer.start();
            }

        } catch (IllegalStateException e) {
            Log.e("MusicService", "playBgm error", e);
        }
    }

    /* ================= 停止（不 stop） ================= */

    public void stopBgm() {
        if (bgmMediaPlayer != null && bgmMediaPlayer.isPlaying()) {
            bgmMediaPlayer.pause();
            bgmMediaPlayer.seekTo(0);
        }
    }

    public void stopBossBgm() {
        if (bgmBossMediaPlayer != null && bgmBossMediaPlayer.isPlaying()) {
            bgmBossMediaPlayer.pause();
            bgmBossMediaPlayer.seekTo(0);
        }
    }

    /* ================= 音效 ================= */

    public void explosionSP() {
        soundPool.play(soundPoolMap.get(1), 1, 1, 1, 0, 1.2f);
    }

    public void hitSP() {
        soundPool.play(soundPoolMap.get(2), 1, 1, 1, 0, 1.2f);
    }

    public void supplySP() {
        soundPool.play(soundPoolMap.get(3), 1, 1, 1, 0, 1.2f);
    }

    public void gameOverbgm() {
        soundPool.play(soundPoolMap.get(4), 1, 1, 1, 0, 1.2f);
    }
}