package org.jsoup.parser;

/* JADX INFO: loaded from: classes10.dex */
public class ParseError {

    /* JADX INFO: renamed from: a */
    private final int f186741a;

    /* JADX INFO: renamed from: b */
    private final String f186742b;

    /* JADX INFO: renamed from: c */
    private final String f186743c;

    ParseError(CharacterReader characterReader, String str) {
        this.f186741a = characterReader.m164403P();
        this.f186742b = characterReader.m164404Q();
        this.f186743c = str;
    }

    ParseError(CharacterReader characterReader, String str, Object... objArr) {
        this.f186741a = characterReader.m164403P();
        this.f186742b = characterReader.m164404Q();
        this.f186743c = String.format(str, objArr);
    }

    public String toString() {
        return "<" + this.f186742b + ">: " + this.f186743c;
    }
}
