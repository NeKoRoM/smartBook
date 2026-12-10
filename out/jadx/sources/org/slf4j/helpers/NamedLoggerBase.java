package org.slf4j.helpers;

import java.io.Serializable;
import org.slf4j.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NamedLoggerBase implements Logger, Serializable {

    /* JADX INFO: renamed from: b */
    protected String f187554b;

    NamedLoggerBase() {
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f187554b;
    }
}
