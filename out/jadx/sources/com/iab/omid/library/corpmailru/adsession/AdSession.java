package com.iab.omid.library.corpmailru.adsession;

import android.support.annotation.Nullable;
import android.view.View;
import com.iab.omid.library.corpmailru.p206d.C12741e;
import com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AdSession {
    public static AdSession createAdSession(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        C12741e.m89793a();
        C12741e.m89796a(adSessionConfiguration, "AdSessionConfiguration is null");
        C12741e.m89796a(adSessionContext, "AdSessionContext is null");
        return new C12724a(adSessionConfiguration, adSessionContext);
    }

    public abstract void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str);

    public abstract void error(ErrorType errorType, String str);

    public abstract void finish();

    public abstract String getAdSessionId();

    public abstract AdSessionStatePublisher getAdSessionStatePublisher();

    public abstract void registerAdView(View view);

    public abstract void removeAllFriendlyObstructions();

    public abstract void removeFriendlyObstruction(View view);

    public abstract void start();
}
