package org.jose4j.json.internal.json_simple.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.jose4j.json.internal.json_simple.JSONArray;
import org.jose4j.json.internal.json_simple.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class JSONParser {

    /* JADX INFO: renamed from: a */
    private LinkedList f186300a;

    /* JADX INFO: renamed from: b */
    private Yylex f186301b = new Yylex(null);

    /* JADX INFO: renamed from: c */
    private Yytoken f186302c = null;

    /* JADX INFO: renamed from: d */
    private int f186303d = 0;

    /* JADX INFO: renamed from: a */
    private List m163869a(ContainerFactory containerFactory) {
        List listMo163846b;
        return (containerFactory == null || (listMo163846b = containerFactory.mo163846b()) == null) ? new JSONArray() : listMo163846b;
    }

    /* JADX INFO: renamed from: b */
    private Map m163870b(ContainerFactory containerFactory) {
        Map mapMo163845a;
        return (containerFactory == null || (mapMo163845a = containerFactory.mo163845a()) == null) ? new JSONObject() : mapMo163845a;
    }

    /* JADX INFO: renamed from: d */
    private void m163871d() throws ParseException, IOException {
        Yytoken yytokenM163890d = this.f186301b.m163890d();
        this.f186302c = yytokenM163890d;
        if (yytokenM163890d == null) {
            this.f186302c = new Yytoken(-1, null);
        }
    }

    /* JADX INFO: renamed from: g */
    private int m163872g(LinkedList linkedList) {
        if (linkedList.size() == 0) {
            return -1;
        }
        return ((Integer) linkedList.getFirst()).intValue();
    }

    /* JADX INFO: renamed from: c */
    public int m163873c() {
        return this.f186301b.m163887a();
    }

    /* JADX INFO: renamed from: e */
    public Object m163874e(Reader reader, ContainerFactory containerFactory) throws ParseException, IOException {
        m163877i(reader);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        do {
            m163871d();
            int i3 = this.f186303d;
            if (i3 == -1) {
                throw new ParseException(m163873c(), 1, this.f186302c);
            }
            if (i3 == 0) {
                int i4 = this.f186302c.f186328a;
                if (i4 == 0) {
                    this.f186303d = 1;
                    linkedList.addFirst(new Integer(1));
                    linkedList2.addFirst(this.f186302c.f186329b);
                } else if (i4 == 1) {
                    this.f186303d = 2;
                    linkedList.addFirst(new Integer(2));
                    linkedList2.addFirst(m163870b(containerFactory));
                } else if (i4 != 3) {
                    this.f186303d = -1;
                } else {
                    this.f186303d = 3;
                    linkedList.addFirst(new Integer(3));
                    linkedList2.addFirst(m163869a(containerFactory));
                }
            } else {
                if (i3 == 1) {
                    if (this.f186302c.f186328a == -1) {
                        return linkedList2.removeFirst();
                    }
                    throw new ParseException(m163873c(), 1, this.f186302c);
                }
                if (i3 == 2) {
                    Yytoken yytoken = this.f186302c;
                    int i5 = yytoken.f186328a;
                    if (i5 == 0) {
                        Object obj = yytoken.f186329b;
                        if (obj instanceof String) {
                            linkedList2.addFirst((String) obj);
                            this.f186303d = 4;
                            linkedList.addFirst(new Integer(4));
                        } else {
                            this.f186303d = -1;
                        }
                    } else if (i5 != 2) {
                        if (i5 != 5) {
                            this.f186303d = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.f186303d = m163872g(linkedList);
                    } else {
                        this.f186303d = 1;
                    }
                } else if (i3 == 3) {
                    int i6 = this.f186302c.f186328a;
                    if (i6 == 0) {
                        ((List) linkedList2.getFirst()).add(this.f186302c.f186329b);
                    } else if (i6 == 1) {
                        List list = (List) linkedList2.getFirst();
                        Map mapM163870b = m163870b(containerFactory);
                        list.add(mapM163870b);
                        this.f186303d = 2;
                        linkedList.addFirst(new Integer(2));
                        linkedList2.addFirst(mapM163870b);
                    } else if (i6 == 3) {
                        List list2 = (List) linkedList2.getFirst();
                        List listM163869a = m163869a(containerFactory);
                        list2.add(listM163869a);
                        this.f186303d = 3;
                        linkedList.addFirst(new Integer(3));
                        linkedList2.addFirst(listM163869a);
                    } else if (i6 != 4) {
                        if (i6 != 5) {
                            this.f186303d = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.f186303d = m163872g(linkedList);
                    } else {
                        this.f186303d = 1;
                    }
                } else if (i3 == 4) {
                    int i7 = this.f186302c.f186328a;
                    if (i7 == 0) {
                        linkedList.removeFirst();
                        ((Map) linkedList2.getFirst()).put((String) linkedList2.removeFirst(), this.f186302c.f186329b);
                        this.f186303d = m163872g(linkedList);
                    } else if (i7 == 1) {
                        linkedList.removeFirst();
                        String str = (String) linkedList2.removeFirst();
                        Map map = (Map) linkedList2.getFirst();
                        Map mapM163870b2 = m163870b(containerFactory);
                        map.put(str, mapM163870b2);
                        this.f186303d = 2;
                        linkedList.addFirst(new Integer(2));
                        linkedList2.addFirst(mapM163870b2);
                    } else if (i7 == 3) {
                        linkedList.removeFirst();
                        String str2 = (String) linkedList2.removeFirst();
                        Map map2 = (Map) linkedList2.getFirst();
                        List listM163869a2 = m163869a(containerFactory);
                        map2.put(str2, listM163869a2);
                        this.f186303d = 3;
                        linkedList.addFirst(new Integer(3));
                        linkedList2.addFirst(listM163869a2);
                    } else if (i7 != 6) {
                        this.f186303d = -1;
                    }
                }
            }
            if (this.f186303d == -1) {
                throw new ParseException(m163873c(), 1, this.f186302c);
            }
        } while (this.f186302c.f186328a != -1);
        throw new ParseException(m163873c(), 1, this.f186302c);
    }

    /* JADX INFO: renamed from: f */
    public Object m163875f(String str, ContainerFactory containerFactory) throws ParseException {
        try {
            return m163874e(new StringReader(str), containerFactory);
        } catch (IOException e3) {
            throw new ParseException(-1, 2, e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m163876h() {
        this.f186302c = null;
        this.f186303d = 0;
        this.f186300a = null;
    }

    /* JADX INFO: renamed from: i */
    public void m163877i(Reader reader) {
        this.f186301b.m163891e(reader);
        m163876h();
    }
}
