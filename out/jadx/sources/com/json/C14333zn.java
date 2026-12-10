package com.json;

import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.zn */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0014J\b\u0010\u0007\u001a\u00020\nH\u0014J$\u0010\u0012\u001a\u00020\n2\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/zn;", "Lcom/ironsource/m7;", "Lcom/ironsource/kb;", NotificationCompat.CATEGORY_EVENT, "", "j", "currentEvent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "c", "", "f", "eventId", "", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "combinedEvents", "a", "g", "h", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14333zn extends AbstractC13734m7 {

    /* JADX INFO: renamed from: P */
    @NotNull
    public static final C14333zn f104923P;

    /* JADX INFO: renamed from: com.ironsource.zn$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/zn$a;", "", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final void m99203a() {
            C14333zn.f104923P.mo94818a(new C13657kb(IronSourceConstants.INIT_DEFERRED_DATA, new C14252xg().m98942a()));
        }
    }

    static {
        C14333zn c14333zn = new C14333zn();
        f104923P = c14333zn;
        c14333zn.f101258H = "outcome";
        c14333zn.f101257G = 0;
        c14333zn.f101259I = IronSourceConstants.PIXEL_EVENT_TYPE;
        c14333zn.m96101e();
    }

    private C14333zn() {
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: a */
    protected void mo96094a(@Nullable ArrayList<C13657kb> combinedEvents) {
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: c */
    protected int mo95519c(@Nullable C13657kb event) {
        return 1;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected void mo95520d() {
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected boolean mo95521d(@Nullable C13657kb currentEvent) {
        return true;
    }

    @Override // com.json.AbstractC13734m7
    @NotNull
    /* JADX INFO: renamed from: e */
    protected String mo95522e(int eventId) {
        return "";
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: f */
    protected void mo95523f(@Nullable C13657kb event) {
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: g */
    protected boolean mo96103g(@Nullable C13657kb event) {
        return false;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: h */
    protected boolean mo96105h(@Nullable C13657kb event) {
        return false;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: j */
    protected boolean mo95524j(@Nullable C13657kb event) {
        return false;
    }
}
