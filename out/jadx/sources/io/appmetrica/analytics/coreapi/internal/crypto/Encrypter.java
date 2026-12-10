package io.appmetrica.analytics.coreapi.internal.crypto;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m150671d2 = {"Lio/appmetrica/analytics/coreapi/internal/crypto/Encrypter;", "", "encrypt", "", "input", "core-api_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface Encrypter {
    @Nullable
    byte[] encrypt(@NotNull byte[] input);
}
