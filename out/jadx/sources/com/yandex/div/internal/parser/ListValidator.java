package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/parser/ListValidator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "isValid", "", "value", "", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface ListValidator<T> {
    boolean isValid(List value);
}
