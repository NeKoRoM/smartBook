package com.p346my.target.common.models;

import androidx.annotation.NonNull;
import com.p346my.target.AbstractC17774e5;

/* JADX INFO: loaded from: classes11.dex */
public final class AudioData extends AbstractC17774e5 {
    private int bitrate;

    private AudioData(@NonNull String str) {
        super(str);
    }

    @NonNull
    public static AudioData newAudioData(@NonNull String str) {
        return new AudioData(str);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public void setBitrate(int i3) {
        this.bitrate = i3;
    }
}
