package ru.yoomoney.sdk.auth.net;

import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m150671d2 = {"agentNamePattern", "Lkotlin/text/Regex;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UserAgentKt {

    @NotNull
    private static final Regex agentNamePattern = new Regex(".+/[0-9.]+\\s.+/[0-9.]+\\s.+");
}
