package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes14.dex */
public final class GameBuffer extends AbstractDataBuffer<Game> {
    public GameBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    public Game get(int i3) {
        return new GameRef(this.mDataHolder, i3);
    }
}
