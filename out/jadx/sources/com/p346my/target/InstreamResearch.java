package com.p346my.target;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.models.IAdLoadingError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class InstreamResearch extends BaseAd {

    @Nullable
    private C17772e3 banner;

    @NonNull
    private final Context context;
    private final int duration;
    private int lastPosition;

    @Nullable
    private InstreamResearchListener listener;

    @Nullable
    private C18140z8 researchProgressTracker;

    @Nullable
    private C17761d9 researchViewabilityTracker;
    private int state;

    public interface InstreamResearchListener {
        void onLoad(@NonNull InstreamResearch instreamResearch);

        void onNoData(@NonNull InstreamResearch instreamResearch, @Nullable IAdLoadingError iAdLoadingError);
    }

    private InstreamResearch(int i3, int i4, @NonNull Context context) {
        super(i3, "instreamresearch");
        this.state = 0;
        this.lastPosition = -1;
        this.duration = i4;
        this.context = context;
        AbstractC17864ja.m117090c("Instream research ad created. Version - 5.22.1");
    }

    private String getReadableState(int i3) {
        if (i3 == 0) {
            return "idle";
        }
        if (i3 == 1) {
            return C14170v8.h.f104169d0;
        }
        if (i3 != 2) {
            return i3 != 3 ? "unknown" : "completed";
        }
        return C14170v8.h.f104171e0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C17823h3 c17823h3, @Nullable IAdLoadingError iAdLoadingError) {
        if (c17823h3 != null) {
            C17772e3 c17772e3M116912c = c17823h3.m116912c();
            this.banner = c17772e3M116912c;
            if (c17772e3M116912c != null) {
                this.researchProgressTracker = C18140z8.m118409a(c17772e3M116912c.getStatHolder());
                this.researchViewabilityTracker = C17761d9.m116672a(this.banner.getStatHolder());
                InstreamResearchListener instreamResearchListener = this.listener;
                if (instreamResearchListener != null) {
                    instreamResearchListener.onLoad(this);
                    return;
                }
                return;
            }
        }
        InstreamResearchListener instreamResearchListener2 = this.listener;
        if (instreamResearchListener2 != null) {
            instreamResearchListener2.onNoData(this, iAdLoadingError);
        }
    }

    @NonNull
    public static InstreamResearch newResearch(int i3, int i4, @NonNull Context context) {
        return new InstreamResearch(i3, i4, context);
    }

    private void trackEvent(@NonNull String str) {
        C17772e3 c17772e3 = this.banner;
        if (c17772e3 != null) {
            ArrayList arrayListM116690b = c17772e3.getStatHolder().m116690b(str);
            if (arrayListM116690b.isEmpty()) {
                return;
            }
            C17779ea.m116730a(arrayListM116690b, this.context);
        }
    }

    public void load() {
        C17789f3.m116754a(this.adConfig, this.metricFactory, this.duration).m117189a(new C17789f3.b() { // from class: com.my.target.ib
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128287a.handleResult((C17823h3) abstractC17985q, c17904m);
            }
        }).mo117190a(this.metricFactory.m117904a(), this.context);
    }

    public void registerPlayerView(@NonNull View view) {
        C17761d9 c17761d9 = this.researchViewabilityTracker;
        if (c17761d9 != null) {
            c17761d9.m116675a(view);
        }
    }

    public void setListener(@Nullable InstreamResearchListener instreamResearchListener) {
        this.listener = instreamResearchListener;
    }

    public void trackFullscreen(boolean z2) {
        trackEvent(z2 ? "fullscreenOn" : "fullscreenOff");
    }

    public void trackMute(boolean z2) {
        trackEvent(z2 ? "volumeOff" : "volumeOn");
    }

    public void trackPause() {
        if (this.state == 1) {
            trackEvent("playbackPaused");
            this.state = 2;
        } else {
            AbstractC17864ja.m117088b("InstreamResearch: Unable to track pause, wrong state " + getReadableState(this.state));
        }
    }

    public void trackProgress(float f3) {
        if (this.state < 1) {
            trackEvent("playbackStarted");
            this.state = 1;
        }
        if (this.state > 1) {
            AbstractC17864ja.m117087a("InstreamResearch: Unable to track progress while state is - " + getReadableState(this.state));
            return;
        }
        int iRound = Math.round(f3);
        int i3 = this.lastPosition;
        if (iRound < i3) {
            trackEvent("rewind");
        } else if (iRound == i3) {
            return;
        }
        this.lastPosition = iRound;
        C17761d9 c17761d9 = this.researchViewabilityTracker;
        if (c17761d9 != null) {
            c17761d9.m116678b(iRound);
        }
        C18140z8 c18140z8 = this.researchProgressTracker;
        if (c18140z8 != null) {
            c18140z8.m118410a(iRound, this.duration, this.context);
        }
    }

    public void trackResume() {
        if (this.state == 2) {
            trackEvent("playbackResumed");
            this.state = 1;
        } else {
            AbstractC17864ja.m117088b("InstreamResearch: VideoAdTracker error - unable to track resume, wrong state " + getReadableState(this.state));
        }
    }

    public void unregisterPlayerView() {
        C17761d9 c17761d9 = this.researchViewabilityTracker;
        if (c17761d9 != null) {
            c17761d9.m116675a((View) null);
        }
    }
}
