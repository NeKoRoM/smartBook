package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hd */
/* JADX INFO: loaded from: classes3.dex */
public class C20698hd implements LocationListener {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21130xd f147533a;

    public C20698hd(@NonNull C21130xd c21130xd) {
        this.f147533a = c21130xd;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(@Nullable Location location) {
        if (location != null) {
            this.f147533a.m133374a(location);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i3, Bundle bundle) {
    }
}
