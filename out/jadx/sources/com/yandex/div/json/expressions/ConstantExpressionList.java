package com.yandex.div.json.expressions;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Disposable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/json/expressions/ConstantExpressionList;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/expressions/ExpressionList;", "", "values", "<init>", "(Ljava/util/List;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "a", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lkotlin/Function1;", "", "callback", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ConstantExpressionList<T> implements ExpressionList<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List values;

    public ConstantExpressionList(List values) {
        Intrinsics.m151744j(values, "values");
        this.values = values;
    }

    @Override // com.yandex.div.json.expressions.ExpressionList
    /* JADX INFO: renamed from: a */
    public List mo124178a(ExpressionResolver resolver) {
        Intrinsics.m151744j(resolver, "resolver");
        return this.values;
    }

    @Override // com.yandex.div.json.expressions.ExpressionList
    /* JADX INFO: renamed from: b */
    public Disposable mo124179b(ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        return Disposable.f131685v8;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getValues() {
        return this.values;
    }

    public boolean equals(Object other) {
        return (other instanceof ConstantExpressionList) && Intrinsics.m151739e(this.values, ((ConstantExpressionList) other).values);
    }

    public int hashCode() {
        return this.values.hashCode() * 16;
    }
}
