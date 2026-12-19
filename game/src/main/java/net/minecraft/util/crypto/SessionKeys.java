package net.minecraft.util.crypto;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.apache.commons.codec.binary.Base32;

public record SessionKeys(
   SessionCommonInfo sessionCommonInfo,
   PublicPeerInfo peerInfoA,
   PublicPeerInfo peerInfoB,
   SecretKey streamAToB,
   SecretKey streamBToA,
   SecretKey authSignature,
   SecretKey integritySignature
) {
   private static final Base32 BASE_32_HEX = Base32.builder().setHexEncodeTable(true).get();
   public static final byte DIGEST_SEPARATOR = 43;

   public SecretKey inboundStreamKey(final SessionKeyExchange.Side ownSide) {
      return switch (ownSide) {
         case A -> this.streamBToA();
         case B -> this.streamAToB();
      };
   }

   public SecretKey outboundStreamKey(final SessionKeyExchange.Side ownSide) {
      return switch (ownSide) {
         case A -> this.streamAToB();
         case B -> this.streamBToA();
      };
   }

   public PublicPeerInfo peerInfo(final SessionKeyExchange.Side ownSide) {
      return switch (ownSide) {
         case A -> this.peerInfoA;
         case B -> this.peerInfoB;
      };
   }

   public String computeKeysAuthenticationDigest() {
      throw new UnsupportedOperationException("HmacSHA256 session digests are unsupported in the browser");
   }

   public byte[] computeIntegrityDigest() {
      throw new UnsupportedOperationException("HmacSHA256 session digests are unsupported in the browser");
   }
}
