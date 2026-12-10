package com.applovin.impl.sdk.network;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4405gm;
import com.applovin.impl.C5137tm;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {

    /* JADX INFO: renamed from: a */
    private final C5018j f58472a;

    public PostbackServiceImpl(C5018j c5018j) {
        this.f58472a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private boolean m52258a(C5056e c5056e) {
        Map mapM52271i = c5056e.m52271i();
        if (mapM52271i == null) {
            return false;
        }
        Object obj = mapM52271i.get(NotificationCompat.CATEGORY_EVENT);
        if ("postinstall".equals(obj)) {
            obj = mapM52271i.get("sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(obj);
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(C5056e.m52367b(this.f58472a).mo52290b(str).mo52287a(false).mo52288a(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(C5056e c5056e, C5137tm.b bVar, AppLovinPostbackListener appLovinPostbackListener) {
        C4405gm c4405gm = new C4405gm(c5056e, bVar, this.f58472a, appLovinPostbackListener);
        c4405gm.m54186a(m52258a(c5056e));
        this.f58472a.m52066i0().m52699a((AbstractRunnableC5321yl) c4405gm, bVar);
    }

    public void dispatchPostbackRequest(C5056e c5056e, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(c5056e, C5137tm.b.OTHER, appLovinPostbackListener);
    }

    public String toString() {
        return "PostbackService{}";
    }
}
