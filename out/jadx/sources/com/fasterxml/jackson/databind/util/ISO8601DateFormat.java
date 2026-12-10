package com.fasterxml.jackson.databind.util;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ISO8601DateFormat extends DateFormat {
    @Override // java.text.DateFormat, java.text.Format
    public Object clone() {
        return this;
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(ISO8601Utils.m65587b(date));
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public Date parse(String str) {
        return ISO8601Utils.m65591f(str, new ParsePosition(0));
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return ISO8601Utils.m65591f(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
