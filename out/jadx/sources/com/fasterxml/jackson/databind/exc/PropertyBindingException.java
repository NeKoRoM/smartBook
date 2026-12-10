package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public abstract class PropertyBindingException extends MismatchedInputException {

    /* JADX INFO: renamed from: g */
    protected final Class f70780g;

    /* JADX INFO: renamed from: h */
    protected final String f70781h;

    /* JADX INFO: renamed from: i */
    protected final Collection f70782i;

    /* JADX INFO: renamed from: j */
    protected transient String f70783j;

    protected PropertyBindingException(JsonParser jsonParser, String str, JsonLocation jsonLocation, Class cls, String str2, Collection collection) {
        super(jsonParser, str, jsonLocation);
        this.f70780g = cls;
        this.f70781h = str2;
        this.f70782i = collection;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException
    /* JADX INFO: renamed from: d */
    public String mo62055d() {
        String str = this.f70783j;
        if (str != null || this.f70782i == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(100);
        int size = this.f70782i.size();
        if (size == 1) {
            sb.append(" (one known property: \"");
            sb.append(String.valueOf(this.f70782i.iterator().next()));
            sb.append('\"');
        } else {
            sb.append(" (");
            sb.append(size);
            sb.append(" known properties: ");
            Iterator it = this.f70782i.iterator();
            while (it.hasNext()) {
                sb.append('\"');
                sb.append(String.valueOf(it.next()));
                sb.append('\"');
                if (sb.length() > 1000) {
                    sb.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sb.append(", ");
                }
            }
        }
        sb.append("])");
        String string = sb.toString();
        this.f70783j = string;
        return string;
    }
}
