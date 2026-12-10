package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes7.dex */
public class PlayerBuffer extends AbstractDataBuffer<Player> {
    public PlayerBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    public Player get(int i3) {
        return new PlayerRef(this.mDataHolder, i3, null);
    }
}
