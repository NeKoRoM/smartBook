package androidx.content;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m150671d2 = {"<anonymous>", "", "Landroidx/datastore/core/DataMigration;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "Landroid/content/Context;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
final class DataStoreDelegateKt$dataStore$1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: g */
    public static final DataStoreDelegateKt$dataStore$1 f36360g = new DataStoreDelegateKt$dataStore$1();

    DataStoreDelegateKt$dataStore$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List invoke(Context it) {
        Intrinsics.m151744j(it, "it");
        return CollectionsKt.m151042n();
    }
}
