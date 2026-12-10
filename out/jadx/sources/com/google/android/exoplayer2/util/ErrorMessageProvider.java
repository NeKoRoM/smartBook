package com.google.android.exoplayer2.util;

import android.util.Pair;
import java.lang.Throwable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface ErrorMessageProvider<T extends Throwable> {
    Pair getErrorMessage(Throwable th);
}
