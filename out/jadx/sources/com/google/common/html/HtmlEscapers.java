package com.google.common.html;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HtmlEscapers {

    /* JADX INFO: renamed from: a */
    private static final Escaper f87759a = Escapers.m81237a().m81239b('\"', "&quot;").m81239b('\'', "&#39;").m81239b('&', "&amp;").m81239b('<', "&lt;").m81239b('>', "&gt;").m81240c();
}
