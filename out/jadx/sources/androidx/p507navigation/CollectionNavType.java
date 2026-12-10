package androidx.p507navigation;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/navigation/CollectionNavType;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/navigation/NavType;", "", "isNullableAllowed", "<init>", "(Z)V", "value", "", "", "l", "(Ljava/lang/Object;)Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Object;", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class CollectionNavType<T> extends NavType<T> {
    public CollectionNavType(boolean z2) {
        super(z2);
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo38528k();

    /* JADX INFO: renamed from: l */
    public abstract List mo38529l(Object value);
}
