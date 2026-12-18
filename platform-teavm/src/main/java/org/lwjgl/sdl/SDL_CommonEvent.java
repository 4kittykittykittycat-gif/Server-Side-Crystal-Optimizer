package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_CommonEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public SDL_CommonEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_CommonEvent set(int p0, long p1) { return this; }
	public SDL_CommonEvent set(SDL_CommonEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_CommonEvent malloc() { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent calloc() { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent create() { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent create(long p0) { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent.Buffer malloc(int p0) { return new SDL_CommonEvent.Buffer(); }
	public static SDL_CommonEvent.Buffer calloc(int p0) { return new SDL_CommonEvent.Buffer(); }
	public static SDL_CommonEvent.Buffer create(int p0) { return new SDL_CommonEvent.Buffer(); }
	public static SDL_CommonEvent.Buffer create(long p0, int p1) { return new SDL_CommonEvent.Buffer(); }
	public static SDL_CommonEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_CommonEvent(); }
	public static SDL_CommonEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_CommonEvent.Buffer(); }
	public static SDL_CommonEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_CommonEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_CommonEvent> {
		private final java.util.ArrayList<SDL_CommonEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_CommonEvent get(int i) { while (items.size() <= i) items.add(new SDL_CommonEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_CommonEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public SDL_CommonEvent.Buffer type(int p0) { return this; }
	}
}
