package com.arkivanov.decompose.mainthread;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/arkivanov/decompose/mainthread/NotOnMainThreadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "currentThreadName", "", "(Ljava/lang/String;)V", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class NotOnMainThreadException extends Exception {
    public NotOnMainThreadException(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Expected to be called on the main thread, but was ");
        sb.append(str == null ? "unknown" : str);
        super(sb.toString());
    }
}
