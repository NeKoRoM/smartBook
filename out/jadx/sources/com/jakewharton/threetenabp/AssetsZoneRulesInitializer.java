package com.jakewharton.threetenabp;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import org.threeten.p424bp.zone.TzdbZoneRulesProvider;
import org.threeten.p424bp.zone.ZoneRulesInitializer;
import org.threeten.p424bp.zone.ZoneRulesProvider;

/* JADX INFO: loaded from: classes3.dex */
final class AssetsZoneRulesInitializer extends ZoneRulesInitializer {

    /* JADX INFO: renamed from: a */
    private final Context f104963a;

    /* JADX INFO: renamed from: b */
    private final String f104964b;

    AssetsZoneRulesInitializer(Context context, String str) {
        this.f104963a = context;
        this.f104964b = str;
    }

    @Override // org.threeten.p424bp.zone.ZoneRulesInitializer
    protected void initializeProviders() {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = this.f104963a.getAssets().open(this.f104964b);
                TzdbZoneRulesProvider tzdbZoneRulesProvider = new TzdbZoneRulesProvider(inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                ZoneRulesProvider.registerProvider(tzdbZoneRulesProvider);
            } catch (IOException e3) {
                throw new IllegalStateException(this.f104964b + " missing from assets", e3);
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }
}
