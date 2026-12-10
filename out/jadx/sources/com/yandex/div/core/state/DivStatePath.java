package com.yandex.div.core.state;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001/BC\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u001a\u0010\b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\rR\u0013\u0010,\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010\rR\u0013\u0010.\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010\r¨\u00060"}, m150671d2 = {"Lcom/yandex/div/core/state/DivStatePath;", "", "", "topLevelStateId", "", "Lkotlin/Pair;", "", "states", "fullPath", "parentFullPath", "<init>", "(JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "divId", "stateId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/core/state/DivStatePath;", "c", "(Ljava/lang/String;)Lcom/yandex/div/core/state/DivStatePath;", "h", "()Ljava/util/List;", "l", "()Lcom/yandex/div/core/state/DivStatePath;", "", CampaignEx.JSON_KEY_AD_K, "()Z", "other", "j", "(Lcom/yandex/div/core/state/DivStatePath;)Z", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "J", "i", "()J", "Ljava/util/List;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "e", "lastStateId", "g", "pathToLastState", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class DivStatePath {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long topLevelStateId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List states;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String fullPath;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String parentFullPath;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0011j\b\u0012\u0004\u0012\u00020\u0006`\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/state/DivStatePath$Companion;", "", "<init>", "()V", "", "path", "Lcom/yandex/div/core/state/DivStatePath;", "f", "(Ljava/lang/String;)Lcom/yandex/div/core/state/DivStatePath;", "", "stateId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Lcom/yandex/div/core/state/DivStatePath;", "somePath", "otherPath", "e", "(Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/state/DivStatePath;)Lcom/yandex/div/core/state/DivStatePath;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Comparator;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final int m120582c(DivStatePath lhs, DivStatePath rhs) {
            if (lhs.getTopLevelStateId() != rhs.getTopLevelStateId()) {
                return (int) (lhs.getTopLevelStateId() - rhs.getTopLevelStateId());
            }
            Intrinsics.m151743i(lhs, "lhs");
            int size = lhs.states.size();
            Intrinsics.m151743i(rhs, "rhs");
            int iMin = Math.min(size, rhs.states.size());
            for (int i3 = 0; i3 < iMin; i3++) {
                Pair pair = (Pair) lhs.states.get(i3);
                Pair pair2 = (Pair) rhs.states.get(i3);
                int iCompareTo = DivStatePathKt.m120589c(pair).compareTo(DivStatePathKt.m120589c(pair2));
                if (iCompareTo != 0 || DivStatePathKt.m120590d(pair).compareTo(DivStatePathKt.m120590d(pair2)) != 0) {
                    return iCompareTo;
                }
            }
            return lhs.states.size() - rhs.states.size();
        }

        /* JADX INFO: renamed from: b */
        public final Comparator m120583b() {
            return new Comparator() { // from class: com.yandex.div.core.state.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DivStatePath.Companion.m120582c((DivStatePath) obj, (DivStatePath) obj2);
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public final DivStatePath m120584d(long stateId) {
            return new DivStatePath(stateId, new ArrayList(), null, null, 12, null);
        }

        /* JADX INFO: renamed from: e */
        public final DivStatePath m120585e(DivStatePath somePath, DivStatePath otherPath) {
            Intrinsics.m151744j(somePath, "somePath");
            Intrinsics.m151744j(otherPath, "otherPath");
            if (somePath.getTopLevelStateId() != otherPath.getTopLevelStateId()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj : somePath.states) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) CollectionsKt.m151154x0(otherPath.states, i3);
                if (pair2 == null || !Intrinsics.m151739e(pair, pair2)) {
                    return new DivStatePath(somePath.getTopLevelStateId(), arrayList, null, null, 12, null);
                }
                arrayList.add(pair);
                i3 = i4;
            }
            return new DivStatePath(somePath.getTopLevelStateId(), arrayList, null, null, 12, null);
        }

        /* JADX INFO: renamed from: f */
        public final DivStatePath m120586f(String path) throws PathFormatException {
            Intrinsics.m151744j(path, "path");
            ArrayList arrayList = new ArrayList();
            List listO0 = StringsKt.m157995O0(path, new String[]{UnityAdsConstants.DefaultUrls.AD_ASSET_PATH}, false, 0, 6, null);
            try {
                long j3 = Long.parseLong((String) listO0.get(0));
                if (listO0.size() % 2 != 1) {
                    throw new PathFormatException("Must be even number of states in path: " + path, null, 2, null);
                }
                IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(1, listO0.size()), 2);
                int first = intProgressionT.getFirst();
                int last = intProgressionT.getLast();
                int step = intProgressionT.getStep();
                if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                    while (true) {
                        arrayList.add(TuplesKt.m150704a(listO0.get(first), listO0.get(first + 1)));
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                }
                return new DivStatePath(j3, arrayList, null, null, 12, null);
            } catch (NumberFormatException e3) {
                throw new PathFormatException("Top level id must be number: " + path, e3);
            }
        }
    }

    public DivStatePath(long j3, List states, String fullPath, String str) {
        Intrinsics.m151744j(states, "states");
        Intrinsics.m151744j(fullPath, "fullPath");
        this.topLevelStateId = j3;
        this.states = states;
        this.fullPath = fullPath;
        this.parentFullPath = str;
    }

    public /* synthetic */ DivStatePath(long j3, List list, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, (i3 & 2) != 0 ? CollectionsKt.m151042n() : list, (i3 & 4) != 0 ? String.valueOf(j3) : str, (i3 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: m */
    public static final DivStatePath m120569m(String str) {
        return INSTANCE.m120586f(str);
    }

    /* JADX INFO: renamed from: b */
    public final DivStatePath m120570b(String divId, String stateId) {
        Intrinsics.m151744j(divId, "divId");
        Intrinsics.m151744j(stateId, "stateId");
        List listR1 = CollectionsKt.m151143r1(this.states);
        listR1.add(TuplesKt.m150704a(divId, stateId));
        return new DivStatePath(this.topLevelStateId, listR1, this.fullPath + '/' + divId + '/' + stateId, this.fullPath);
    }

    /* JADX INFO: renamed from: c */
    public final DivStatePath m120571c(String divId) {
        Intrinsics.m151744j(divId, "divId");
        return new DivStatePath(this.topLevelStateId, this.states, this.fullPath + '/' + divId, this.fullPath);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFullPath() {
        return this.fullPath;
    }

    /* JADX INFO: renamed from: e */
    public final String m120573e() {
        if (this.states.isEmpty()) {
            return null;
        }
        return DivStatePathKt.m120590d((Pair) CollectionsKt.m151093G0(this.states));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DivStatePath)) {
            return false;
        }
        DivStatePath divStatePath = (DivStatePath) other;
        return this.topLevelStateId == divStatePath.topLevelStateId && Intrinsics.m151739e(this.states, divStatePath.states) && Intrinsics.m151739e(this.fullPath, divStatePath.fullPath) && Intrinsics.m151739e(this.parentFullPath, divStatePath.parentFullPath);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getParentFullPath() {
        return this.parentFullPath;
    }

    /* JADX INFO: renamed from: g */
    public final String m120575g() {
        if (this.states.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        long j3 = this.topLevelStateId;
        List list = this.states;
        sb.append(new DivStatePath(j3, list.subList(0, list.size() - 1), null, null, 12, null));
        sb.append('/');
        sb.append(DivStatePathKt.m120589c((Pair) CollectionsKt.m151093G0(this.states)));
        return sb.toString();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getStates() {
        return this.states;
    }

    public int hashCode() {
        int iM42684a = ((((AbstractC3742q.m42684a(this.topLevelStateId) * 31) + this.states.hashCode()) * 31) + this.fullPath.hashCode()) * 31;
        String str = this.parentFullPath;
        return iM42684a + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTopLevelStateId() {
        return this.topLevelStateId;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m120578j(DivStatePath other) {
        Intrinsics.m151744j(other, "other");
        if (this.topLevelStateId != other.topLevelStateId || this.states.size() >= other.states.size()) {
            return false;
        }
        int i3 = 0;
        for (Object obj : this.states) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Pair pair = (Pair) obj;
            Pair pair2 = (Pair) other.states.get(i3);
            if (!Intrinsics.m151739e(DivStatePathKt.m120589c(pair), DivStatePathKt.m120589c(pair2)) || !Intrinsics.m151739e(DivStatePathKt.m120590d(pair), DivStatePathKt.m120590d(pair2))) {
                return false;
            }
            i3 = i4;
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m120579k() {
        return this.states.isEmpty();
    }

    /* JADX INFO: renamed from: l */
    public final DivStatePath m120580l() {
        if (m120579k()) {
            return this;
        }
        List listR1 = CollectionsKt.m151143r1(this.states);
        CollectionsKt.m151071P(listR1);
        return new DivStatePath(this.topLevelStateId, listR1, null, null, 12, null);
    }

    public String toString() {
        if (this.states.isEmpty()) {
            return String.valueOf(this.topLevelStateId);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.topLevelStateId);
        sb.append('/');
        List<Pair> list = this.states;
        ArrayList arrayList = new ArrayList();
        for (Pair pair : list) {
            CollectionsKt.m151060E(arrayList, CollectionsKt.m151045q(DivStatePathKt.m120589c(pair), DivStatePathKt.m120590d(pair)));
        }
        sb.append(CollectionsKt.m151091E0(arrayList, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null));
        return sb.toString();
    }
}
