import serial
import requests
import json
import time
from datetime import datetime

PORTA_SERIAL = '/dev/ttyACM0'

URL_API = 'http://localhost:8080/api/sensor/activation/register/1'

print("Iniciando receptor...")

try:
    arduino = serial.Serial(PORTA_SERIAL, 9600, timeout=1)
    time.sleep(2)
    print(f"Conectado à porta serial {PORTA_SERIAL}")
except serial.SerialException as e:
    print(f"Erro ao conectar à porta serial: {e}")
    print(f"Detalhe do do erro: {e}")
    exit(1)
    
while True:
    try:
        linha_de_dados = arduino.readline().decode('utf-8').strip()
        
        if linha_de_dados:
            print(f"Dado recebido: {linha_de_dados}")
            
            try:
                dados_recebidos = json.loads(linha_de_dados)
                
                if 'movimento_detectado' in dados_recebidos:
                    dados_recebidos['timestamp'] = datetime.now().isoformat()
                    
                    response = requests.post(URL_API, json=dados_recebidos)
                    
                    print(f"API respondeu com o código de status: {response.status_code}")
                    
                    if response.status_code == 201:
                        print("Dado enviado com sucesso para a API.")
                    else:
                        print(f"Erro ao enviar dado para a API: {response.status_code} - {response.text}")
                        
                else:
                    print("-> Dado recebido não contém a chave 'movimento_detectado'. Ignorando.")

            except json.JSONDecodeError:
                print("-> Dado recebido não é um JSON válido. Ignorando.")
            except requests.exceptions.RequestException as e:
                print(f"ERRO: Falha ao conectar com a API. Verifique a URL e sua conexão.")
                print(f"Detalhe do erro: {e}")

    except KeyboardInterrupt:
        print("\nPrograma encerrado pelo usuário.")
        break
    except Exception as e:
        print(f"Ocorreu um erro inesperado: {e}")
        break

arduino.close()
print("Conexão com a porta serial foi fechada.")
    
