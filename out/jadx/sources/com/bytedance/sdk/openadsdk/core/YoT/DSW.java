package com.bytedance.sdk.openadsdk.core.YoT;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class DSW {
    protected VastProperties AlY;

    /* JADX INFO: renamed from: tN */
    protected String f66346tN;

    /* JADX INFO: renamed from: vc */
    private final AdEvents f66347vc;

    /* JADX INFO: renamed from: wN */
    private final AdSession f66348wN;
    private boolean DSW = false;
    protected boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    protected int f66345Sg = 0;

    public DSW(AdSession adSession, AdEvents adEvents, View view) {
        this.f66348wN = adSession;
        this.f66347vc = adEvents;
        this.f66346tN = adSession.getAdSessionId();
        YFl(view);
    }

    public void AlY() {
        YFl(3);
    }

    /* JADX INFO: renamed from: Sg */
    void m58995Sg() {
        YFl(1);
    }

    /* JADX INFO: renamed from: Sg */
    void mo58996Sg(int i3) {
    }

    void YFl(float f3, boolean z2) {
    }

    public void YFl(int i3) {
        int i4;
        if (this.f66348wN == null || this.f66347vc == null || !C6662wN.m59055tN()) {
            return;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4 || (i4 = this.f66345Sg) == 0 || i4 == 4) {
                        return;
                    }
                    this.f66348wN.finish();
                    this.YFl = false;
                } else {
                    if (this.DSW) {
                        return;
                    }
                    int i5 = this.f66345Sg;
                    if (i5 != 1 && i5 != 2) {
                        return;
                    }
                    this.f66347vc.impressionOccurred();
                    this.DSW = true;
                }
            } else {
                if (this.f66345Sg != 0) {
                    return;
                }
                this.f66348wN.start();
                if (this.AlY == null) {
                    this.AlY = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.f66347vc.loaded(this.AlY);
                this.YFl = true;
                this.AlY = null;
            }
        } else {
            if (this.f66345Sg != 0) {
                return;
            }
            this.f66348wN.start();
            this.f66347vc.loaded();
            this.YFl = true;
        }
        this.f66345Sg = i3;
    }

    void YFl(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.f66348wN) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void YFl(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.f66348wN;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public void YFl(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            YFl((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }

    public void YFl(boolean z2) {
    }

    public void YFl(boolean z2, float f3) {
    }

    boolean YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    void m58997tN() {
        YFl(4);
    }
}
