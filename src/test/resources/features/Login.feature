@login
Feature: Standart istifadəçi girişi

  @positive
  Scenario: İstifadəçi düzgün məlumatlarla daxil ola bilməlidir
    Given İstifadəçi Saucedemo səhifəsinə gedir
    When İstifadəçi "standard_user" adını daxil edir
    And İstifadəçi "secret_sauce" şifrəsini daxil edir
    And Login düyməsini sıxır
    Then İstifadəçi ana səhifəyə keçdiyini təsdiqləyir

  @negative
  Scenario: İstifadəçi səhv şifrə ilə daxil ola bilməməlidir
    Given İstifadəçi Saucedemo səhifəsinə gedir
    When İstifadəçi "standard_user" adını daxil edir
    And İstifadəçi "wrong_password" şifrəsini daxil edir
    And Login düyməsini sıxır
    Then İstifadəçi "Epic sadface: Username and password do not match any user in this service" xətasını görməlidir