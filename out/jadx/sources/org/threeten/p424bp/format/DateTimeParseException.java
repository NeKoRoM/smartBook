package org.threeten.p424bp.format;

import org.threeten.p424bp.DateTimeException;

/* JADX INFO: loaded from: classes9.dex */
public class DateTimeParseException extends DateTimeException {
    private static final long serialVersionUID = 4304633501674722597L;
    private final int errorIndex;
    private final String parsedString;

    public DateTimeParseException(String str, CharSequence charSequence, int i3) {
        super(str);
        this.parsedString = charSequence.toString();
        this.errorIndex = i3;
    }

    public DateTimeParseException(String str, CharSequence charSequence, int i3, Throwable th) {
        super(str, th);
        this.parsedString = charSequence.toString();
        this.errorIndex = i3;
    }

    public int getErrorIndex() {
        return this.errorIndex;
    }

    public String getParsedString() {
        return this.parsedString;
    }
}
