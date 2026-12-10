package org.threeten.p424bp.chrono;

import java.util.Locale;
import org.threeten.p424bp.format.TextStyle;
import org.threeten.p424bp.temporal.TemporalAccessor;
import org.threeten.p424bp.temporal.TemporalAdjuster;

/* JADX INFO: loaded from: classes9.dex */
public interface Era extends TemporalAccessor, TemporalAdjuster {
    String getDisplayName(TextStyle textStyle, Locale locale);

    int getValue();
}
