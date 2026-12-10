package com.yandex.div.json.expressions;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.CompositeDisposable;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J1\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R&\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\"¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/json/expressions/MutableExpressionList;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/expressions/ExpressionList;", "", C14170v8.h.f104159W, "", "Lcom/yandex/div/json/expressions/Expression;", "expressions", "Lcom/yandex/div/internal/parser/ListValidator;", "listValidator", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/internal/parser/ListValidator;Lcom/yandex/div/json/ParsingErrorLogger;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "a", "Lkotlin/Function1;", "", "callback", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div/json/ParsingErrorLogger;", "e", "lastValidValuesList", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class MutableExpressionList<T> implements ExpressionList<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List expressions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ListValidator listValidator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List lastValidValuesList;

    public MutableExpressionList(String key, List expressions, ListValidator listValidator, ParsingErrorLogger logger) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(expressions, "expressions");
        Intrinsics.m151744j(listValidator, "listValidator");
        Intrinsics.m151744j(logger, "logger");
        this.key = key;
        this.expressions = expressions;
        this.listValidator = listValidator;
        this.logger = logger;
    }

    /* JADX INFO: renamed from: d */
    private final List m124202d(ExpressionResolver resolver) {
        List list = this.expressions;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Expression) it.next()).mo124184c(resolver));
        }
        if (this.listValidator.isValid(arrayList)) {
            return arrayList;
        }
        throw ParsingExceptionKt.m124147c(this.key, arrayList);
    }

    @Override // com.yandex.div.json.expressions.ExpressionList
    /* JADX INFO: renamed from: a */
    public List mo124178a(ExpressionResolver resolver) {
        Intrinsics.m151744j(resolver, "resolver");
        try {
            List listM124202d = m124202d(resolver);
            this.lastValidValuesList = listM124202d;
            return listM124202d;
        } catch (ParsingException e3) {
            this.logger.mo123477a(e3);
            List list = this.lastValidValuesList;
            if (list != null) {
                return list;
            }
            throw e3;
        }
    }

    @Override // com.yandex.div.json.expressions.ExpressionList
    /* JADX INFO: renamed from: b */
    public Disposable mo124179b(final ExpressionResolver resolver, final Function1 callback) {
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.yandex.div.json.expressions.MutableExpressionList$observe$itemCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m124204b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                callback.invoke(this.mo124178a(resolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m124204b(obj);
                return Unit.f175455a;
            }
        };
        if (this.expressions.size() == 1) {
            return ((Expression) CollectionsKt.m151148u0(this.expressions)).mo124186f(resolver, function1);
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Iterator<T> it = this.expressions.iterator();
        while (it.hasNext()) {
            compositeDisposable.m119934a(((Expression) it.next()).mo124186f(resolver, function1));
        }
        return compositeDisposable;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getExpressions() {
        return this.expressions;
    }

    public boolean equals(Object other) {
        return (other instanceof MutableExpressionList) && Intrinsics.m151739e(this.expressions, ((MutableExpressionList) other).expressions);
    }

    public int hashCode() {
        return this.expressions.hashCode() * 16;
    }
}
