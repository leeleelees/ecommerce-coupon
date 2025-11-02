package com.lee.commerce.productdomain.common.enums;

public enum ProductCategory {
  SMARTPHONES("스마트폰"),
  LAPTOPS("노트북"),
  TABLETS("태블릿"),
  HEADPHONES("헤드폰/이어폰"),
  CAMERAS("카메라"),
  GAMING("게임용품"),
  HOME_APPLIANCES("가전제품"),

  MENS_CLOTHING("남성의류"),
  WOMENS_CLOTHING("여성의류"),
  SHOES("신발"),
  BAGS("가방/지갑"),
  ACCESSORIES("액세서리"),
  COSMETICS("화장품"),
  PERFUME("향수"),

  FURNITURE("가구"),
  BEDDING("침구용품"),
  KITCHEN("주방용품"),
  BATHROOM("욕실용품"),
  CLEANING("청소용품"),

  SNACKS("과자/간식"),
  BEVERAGES("음료"),
  HEALTH_FOOD("건강식품"),
  COFFEE_TEA("커피/차"),

  FITNESS("운동용품"),
  OUTDOOR("아웃도어"),
  BICYCLE("자전거"),

  BOOKS("도서"),
  STATIONERY("문구용품"),

  PET_SUPPLIES("반려동물용품"),
  CAR_ACCESSORIES("자동차용품"),
  BABY_KIDS("유아/아동용품"),
  GIFTS("선물/기념품");

  private String name;

  ProductCategory(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

}
