package com.bytedance.sdk.openadsdk.core.YoT;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: classes3.dex */
public class NjR extends DSW {

    /* JADX INFO: renamed from: vc */
    private boolean f66349vc;

    /* JADX INFO: renamed from: wN */
    @NonNull
    private final MediaEvents f66350wN;

    public NjR(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.f66350wN = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo58996Sg(int i3) {
        if (YFl()) {
            switch (i3) {
                case 0:
                    this.f66350wN.pause();
                    break;
                case 1:
                    this.f66350wN.resume();
                    break;
                case 2:
                case 14:
                    this.f66350wN.skipped();
                    break;
                case 4:
                    this.f66350wN.bufferStart();
                    break;
                case 5:
                    this.f66350wN.bufferFinish();
                    break;
                case 6:
                    this.f66350wN.firstQuartile();
                    break;
                case 7:
                    this.f66350wN.midpoint();
                    break;
                case 8:
                    this.f66350wN.thirdQuartile();
                    break;
                case 9:
                    this.f66350wN.complete();
                    break;
                case 10:
                    this.f66350wN.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.f66350wN.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.f66350wN.volumeChange(this.f66349vc ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.f66350wN.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.DSW
    public void YFl(float f3, boolean z2) {
        if (YFl()) {
            this.f66350wN.start(f3, z2 ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.DSW
    public void YFl(boolean z2) {
        this.f66349vc = z2;
        mo58996Sg(12);
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.DSW
    public void YFl(boolean z2, float f3) {
        if (z2) {
            this.AlY = VastProperties.createVastPropertiesForSkippableMedia(f3, true, Position.STANDALONE);
        } else {
            this.AlY = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        YFl(2);
    }
}
