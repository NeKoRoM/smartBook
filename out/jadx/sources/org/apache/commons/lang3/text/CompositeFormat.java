package org.apache.commons.lang3.text;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class CompositeFormat extends Format {

    /* JADX INFO: renamed from: b */
    private final Format f185718b;

    /* JADX INFO: renamed from: c */
    private final Format f185719c;

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        return this.f185719c.format(obj, stringBuffer, fieldPosition);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.f185718b.parseObject(str, parsePosition);
    }
}
