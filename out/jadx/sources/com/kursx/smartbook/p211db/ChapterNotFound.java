package com.kursx.smartbook.p211db;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0004\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/db/ChapterNotFound;", "Lcom/kursx/smartbook/db/BookException;", "string", "", "<init>", "(Ljava/lang/String;)V", "path", "", "", "(Ljava/util/List;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChapterNotFound extends BookException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterNotFound(String string) {
        super(string, (DefaultConstructorMarker) null);
        Intrinsics.m151744j(string, "string");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChapterNotFound(List path) {
        this("Chapter not found: " + CollectionsKt.m151091E0(path, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null));
        Intrinsics.m151744j(path, "path");
    }
}
