package com.json;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.y2 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J#\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/y2;", "", "", "width", "Landroid/content/Context;", "context", "a", "(Ljava/lang/Integer;Landroid/content/Context;)I", "", "Lcom/unity3d/mediation/LevelPlayAdSize;", "fallbackSortedList", "maxHeight", "maxWidth", "(Landroid/content/Context;Ljava/lang/Integer;)Lcom/unity3d/mediation/LevelPlayAdSize;", "Lcom/ironsource/h1;", "Lcom/ironsource/h1;", "adSizeTools", "<init>", "(Lcom/ironsource/h1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14275y2 {

    /* JADX INFO: renamed from: c */
    private static final int f104653c = -1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13537h1 adSizeTools;

    /* JADX INFO: renamed from: com.ironsource.y2$b */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt.m151394d(Integer.valueOf(((LevelPlayAdSize) t3).getWidth()), Integer.valueOf(((LevelPlayAdSize) t2).getWidth()));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.y2$c */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$1"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Comparator f104655a;

        public c(Comparator comparator) {
            this.f104655a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            int iCompare = this.f104655a.compare(t2, t3);
            return iCompare != 0 ? iCompare : ComparisonsKt.m151394d(Integer.valueOf(((LevelPlayAdSize) t3).getHeight()), Integer.valueOf(((LevelPlayAdSize) t2).getHeight()));
        }
    }

    public C14275y2(@NotNull C13537h1 adSizeTools) {
        Intrinsics.m151744j(adSizeTools, "adSizeTools");
        this.adSizeTools = adSizeTools;
    }

    /* JADX INFO: renamed from: a */
    private final int m99004a(Integer width, Context context) {
        if (width != null && width.intValue() < 0) {
            IronLog.API.info(C13537h1.m94958a(this.adSizeTools, "Width is invalid, screen width will be used", (String) null, 2, (Object) null));
        } else if (width != null) {
            return width.intValue();
        }
        return C13831na.f102258a.m97096b(context);
    }

    /* JADX INFO: renamed from: a */
    private final List<LevelPlayAdSize> m99005a() {
        return CollectionsKt.m151116d1(this.adSizeTools.m94965b(), new c(new b()));
    }

    /* JADX INFO: renamed from: a */
    private final List<LevelPlayAdSize> m99006a(List<LevelPlayAdSize> fallbackSortedList, int maxHeight, int maxWidth) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : fallbackSortedList) {
            LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
            if (levelPlayAdSize.getHeight() <= maxHeight && levelPlayAdSize.getWidth() <= maxWidth) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final LevelPlayAdSize m99007a(@NotNull Context context, @Nullable Integer width) {
        LevelPlayAdSize levelPlayAdSize;
        int i3;
        LevelPlayAdSize levelPlayAdSizeCreateCustomSize;
        Intrinsics.m151744j(context, "context");
        if (!this.adSizeTools.m94966d()) {
            IronLog.API.error(C13537h1.m94958a(this.adSizeTools, "The SDK must be successfully initialized to create an Adaptive Ad Size", (String) null, 2, (Object) null));
            return null;
        }
        int iM99004a = m99004a(width, context);
        int iM94963b = this.adSizeTools.m94963b(context);
        int iM94961a = this.adSizeTools.m94961a(iM99004a);
        List<LevelPlayAdSize> listM99005a = m99005a();
        Iterator<T> it = m99006a(listM99005a, iM94963b, iM99004a).iterator();
        while (true) {
            if (!it.hasNext()) {
                levelPlayAdSize = null;
                break;
            }
            levelPlayAdSize = (LevelPlayAdSize) it.next();
            if (levelPlayAdSize.getWidth() <= iM99004a && (levelPlayAdSize.getHeight() <= iM94961a || iM94961a == -1)) {
                iM94961a = Math.max(iM94961a, levelPlayAdSize.getHeight());
                break;
            }
        }
        if (levelPlayAdSize == null) {
            int height = ((LevelPlayAdSize) CollectionsKt.m151093G0(listM99005a)).getHeight();
            i3 = height;
            levelPlayAdSizeCreateCustomSize = LevelPlayAdSize.INSTANCE.createCustomSize(iM99004a, height);
        } else {
            i3 = iM94961a;
            levelPlayAdSizeCreateCustomSize = levelPlayAdSize;
        }
        IronLog.INTERNAL.info(C13537h1.m94958a(this.adSizeTools, "Adaptive: " + iM99004a + 'x' + i3 + " Fallback: " + levelPlayAdSizeCreateCustomSize, (String) null, 2, (Object) null));
        return new LevelPlayAdSize(iM99004a, i3, C13775l.f101747f, true, levelPlayAdSizeCreateCustomSize);
    }
}
