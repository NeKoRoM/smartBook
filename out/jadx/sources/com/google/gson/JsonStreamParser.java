package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class JsonStreamParser implements Iterator<JsonElement> {

    /* JADX INFO: renamed from: b */
    private final JsonReader f92668b;

    /* JADX INFO: renamed from: c */
    private final Object f92669c;

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonElement next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        try {
            return Streams.m87232a(this.f92668b);
        } catch (OutOfMemoryError e3) {
            throw new JsonParseException("Failed parsing JSON source to Json", e3);
        } catch (StackOverflowError e4) {
            throw new JsonParseException("Failed parsing JSON source to Json", e4);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z2;
        synchronized (this.f92669c) {
            try {
                try {
                    try {
                        z2 = this.f92668b.mo87267Y() != JsonToken.END_DOCUMENT;
                    } catch (IOException e3) {
                        throw new JsonIOException(e3);
                    }
                } catch (MalformedJsonException e4) {
                    throw new JsonSyntaxException(e4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
