INSERT INTO insurance_products (name, category, description, monthly_premium, coverage_amount, image_url, features, is_popular)
VALUES
('삼성생명 인터넷정기보험', '생명보험', '합리적인 보험료로 가족의 생활을 보장하는 정기보험입니다. 인터넷 가입 시 보험료 할인 혜택을 제공합니다.', 15000, '1억원', '/images/life-insurance.png', '사망보장,재해사망추가보장,보험료할인', true),
('삼성생명 건강보험', '건강보험', '암, 뇌출혈, 급성심근경색 등 주요 질병을 종합적으로 보장하는 건강보험입니다.', 35000, '3천만원', '/images/health-insurance.png', '암진단비,뇌출혈진단비,급성심근경색진단비,수술비', true),
('삼성생명 저축보험', '저축보험', '안정적인 수익과 함께 노후를 준비하는 저축성 보험상품입니다.', 100000, '납입보험료 + 이자', '/images/savings-insurance.png', '복리이자,비과세혜택,연금전환가능', false),
('삼성생명 운전자보험', '운전자보험', '운전 중 발생할 수 있는 각종 사고와 법률비용을 보장합니다.', 20000, '교통사고처리지원금 3천만원', '/images/driver-insurance.png', '교통사고처리지원금,벌금,변호사선임비용', true),
('삼성생명 어린이보험', '어린이보험', '자녀의 성장과정에서 발생할 수 있는 질병과 상해를 종합보장합니다.', 45000, '입원일당 5만원', '/images/child-insurance.png', '소아암진단비,골절진단비,화상진단비,입원일당', true),
('삼성생명 연금보험', '연금보험', '은퇴 후 안정적인 노후생활을 위한 연금보험입니다.', 200000, '연금월액 최대 100만원', '/images/pension-insurance.png', '종신연금,확정연금,상속연금,세액공제', false);
