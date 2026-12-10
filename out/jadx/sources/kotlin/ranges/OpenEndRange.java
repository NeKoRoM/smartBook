package kotlin.ranges;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;

/* JADX INFO: loaded from: classes14.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\bg\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003R\u0014\u0010\u0006\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lkotlin/ranges/OpenEndRange;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "getStart", "()Ljava/lang/Comparable;", "start", "f", "endExclusive", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@WasExperimental
public interface OpenEndRange<T extends Comparable<? super T>> {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static boolean m151899a(OpenEndRange openEndRange) {
            return openEndRange.getStart().compareTo(openEndRange.mo151860f()) >= 0;
        }
    }

    /* JADX INFO: renamed from: f */
    Comparable mo151860f();

    Comparable getStart();
}
