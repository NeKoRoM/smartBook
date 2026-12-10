package com.yandex.div.data;

import com.yandex.div.json.ParsingEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/json/ParsingEnvironment;", "Lcom/yandex/div/data/ErrorsCollectorEnvironment;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;)Lcom/yandex/div/data/ErrorsCollectorEnvironment;", "div-data_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ErrorsCollectorEnvironmentKt {
    /* JADX INFO: renamed from: a */
    public static final ErrorsCollectorEnvironment m122798a(ParsingEnvironment parsingEnvironment) {
        Intrinsics.m151744j(parsingEnvironment, "<this>");
        return new ErrorsCollectorEnvironment(parsingEnvironment);
    }
}
