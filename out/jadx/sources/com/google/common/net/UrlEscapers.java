package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class UrlEscapers {

    /* JADX INFO: renamed from: a */
    private static final Escaper f88056a = new PercentEscaper("-_.*", true);

    /* JADX INFO: renamed from: b */
    private static final Escaper f88057b = new PercentEscaper("-._~!$'()*,;&=@:+", false);

    /* JADX INFO: renamed from: c */
    private static final Escaper f88058c = new PercentEscaper("-._~!$'()*,;&=@:+/?", false);
}
