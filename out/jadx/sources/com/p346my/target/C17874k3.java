package com.p346my.target;

import android.content.Context;
import com.json.C13467f5;
import com.p346my.target.instreamads.InstreamAd;
import com.p346my.target.instreamads.InstreamAdVideoMotionPlayer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.my.target.k3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C17874k3 implements InstreamAdVideoMotionPlayer.VideoMotionPlayerListener {

    /* JADX INFO: renamed from: a */
    public final C18116y0 f128359a;

    /* JADX INFO: renamed from: b */
    public InstreamAdVideoMotionPlayer f128360b;

    /* JADX INFO: renamed from: c */
    public a f128361c;

    /* JADX INFO: renamed from: d */
    public C18046ta f128362d;

    /* JADX INFO: renamed from: e */
    public Set f128363e;

    /* JADX INFO: renamed from: com.my.target.k3$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117111a(C18046ta c18046ta);

        /* JADX INFO: renamed from: b */
        void mo117112b(C18046ta c18046ta);
    }

    public C17874k3(C18116y0 c18116y0) {
        this.f128359a = c18116y0;
    }

    /* JADX INFO: renamed from: a */
    public static C17874k3 m117107a(C18116y0 c18116y0) {
        return new C17874k3(c18116y0);
    }

    /* JADX INFO: renamed from: a */
    public void m117108a(InstreamAdVideoMotionPlayer instreamAdVideoMotionPlayer) {
        this.f128360b = instreamAdVideoMotionPlayer;
        instreamAdVideoMotionPlayer.setVideoMotionPlayerListener(this);
    }

    /* JADX INFO: renamed from: a */
    public void m117109a(a aVar) {
        this.f128361c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m117110a(C18046ta c18046ta, InstreamAd.InstreamAdVideoMotionBanner instreamAdVideoMotionBanner) {
        this.f128362d = c18046ta;
        this.f128363e = new HashSet();
        InstreamAdVideoMotionPlayer instreamAdVideoMotionPlayer = this.f128360b;
        if (instreamAdVideoMotionPlayer != null) {
            instreamAdVideoMotionPlayer.playVideoMotionBanner(instreamAdVideoMotionBanner);
            return;
        }
        AbstractC17864ja.m117087a("InstreamVideoMotionController: can't start videoMotionBanner. VideoMotionPlayer is null");
        a aVar = this.f128361c;
        if (aVar == null) {
            return;
        }
        aVar.mo117111a(c18046ta);
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onBannerComplete(Context context) {
        a aVar;
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null || (aVar = this.f128361c) == null) {
            return;
        }
        C17779ea.m116730a(c18046ta.getStatHolder().m116690b("playbackCompleted"), context);
        aVar.mo117111a(c18046ta);
        this.f128362d = null;
        this.f128363e = null;
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onBannerShow(Context context) {
        a aVar;
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null || (aVar = this.f128361c) == null) {
            return;
        }
        C17762da statHolder = c18046ta.getStatHolder();
        C17779ea.m116730a(statHolder.m116690b("playbackStarted"), context);
        String strM117177d = C17881ka.m117177d(context);
        if (strM117177d != null) {
            C17779ea.m116730a(statHolder.m116683a(strM117177d), context);
        }
        aVar.mo117112b(c18046ta);
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onCloseByUser(Context context) {
        a aVar;
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null || (aVar = this.f128361c) == null) {
            return;
        }
        C17779ea.m116730a(c18046ta.getStatHolder().m116690b("closedByUser"), context);
        aVar.mo117111a(c18046ta);
        this.f128362d = null;
        this.f128363e = null;
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onError(String str, Context context) {
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null) {
            return;
        }
        C17779ea.m116730a(c18046ta.getStatHolder().m116690b("playbackError"), context);
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onHeaderClick(Context context) {
        C17972p3 internalVideoMotionData;
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null || (internalVideoMotionData = c18046ta.getInternalVideoMotionData()) == null) {
            return;
        }
        C17925n3 c17925n3 = internalVideoMotionData.f128803a;
        C17779ea.m116730a(c17925n3.f128568f.m116690b("click"), context);
        this.f128359a.m118271a(c18046ta, c17925n3.f128570h, c17925n3.f128571i, c17925n3.f128569g, context);
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onItemClick(String str, Context context) {
        C17972p3 internalVideoMotionData;
        C17989q3 c17989q3;
        C18046ta c18046ta = this.f128362d;
        if (c18046ta == null || (internalVideoMotionData = c18046ta.getInternalVideoMotionData()) == null) {
            return;
        }
        Iterator it = internalVideoMotionData.f128804b.iterator();
        do {
            if (!it.hasNext()) {
                c17989q3 = null;
                break;
            }
            c17989q3 = (C17989q3) it.next();
        } while (!c17989q3.f128886a.equals(str));
        if (c17989q3 == null) {
            return;
        }
        C17779ea.m116730a(c17989q3.f128891f.m116690b("click"), context);
        this.f128359a.m118271a(c18046ta, c17989q3.f128895j, c17989q3.f128896k, c17989q3.f128894i, context);
    }

    @Override // com.my.target.instreamads.InstreamAdVideoMotionPlayer.VideoMotionPlayerListener
    public void onItemShow(String str, Context context) {
        C18046ta c18046ta;
        C17972p3 internalVideoMotionData;
        C17989q3 c17989q3;
        Set set = this.f128363e;
        if (set == null || set.contains(str) || (c18046ta = this.f128362d) == null || (internalVideoMotionData = c18046ta.getInternalVideoMotionData()) == null) {
            return;
        }
        Iterator it = internalVideoMotionData.f128804b.iterator();
        do {
            if (!it.hasNext()) {
                c17989q3 = null;
                break;
            }
            c17989q3 = (C17989q3) it.next();
        } while (!c17989q3.f128886a.equals(str));
        if (c17989q3 == null) {
            return;
        }
        this.f128363e.add(str);
        C17779ea.m116730a(c17989q3.f128891f.m116690b(C13467f5.f100134u), context);
    }
}
